package com.larpclient;

import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class ee {
   private final sd p;
   private final Vec3 E;
   private final Quaternionf j;
   private final double r;
   private final boolean R;
   private String B = "Matte";
   private Vec3 G = new Vec3(0.0, 0.3, 1.0).normalize();
   private static  String[] a;
   private static  String[] b;

   public ee k(String var1, Vec3 var2) {
      this.B = var1;
      this.G = var2;
      return this;
   }

   public ee(sd var1, Vec3 var2, Quaternionf var3, double var4, boolean var6) {
      this.p = var1;
      this.E = var2;
      this.j = var3;
      this.r = var4;
      this.R = var6;
   }

   public Vec3 J(double var1, double var3, double var5) {
      Vector3f var7 = this.j.transform(new Vector3f((float)(var1 * this.r), (float)(var3 * this.r), (float)(var5 * this.r)));
      return this.E.add(var7.x, var7.y, var7.z);
   }

   private void L(double var1, double var3, double var5, int var7) {
      Vec3 var8 = this.J(var1, var3, var5);
      this.p.vertex(var8.x, var8.y, var8.z, var7);
   }

   public void M(Vec3 var1, Vec3 var2, Vec3 var3, Vec3 var4, int var5) {
      int var10000 = ((mu.a)null).w;
      Vec3 var7 = var2.subtract(var1).cross(var3.subtract(var1)).normalize();
      int var6 = var10000;
      double var8 = this.R ? 1.0 : 0.68 + 0.32 * Math.max(0.0, var7.dot(new Vec3(-0.35, 0.8, 0.45).normalize()));
      int var10 = gb.o(var5, var5 & 0xFF000000, 1.0 - var8);
      Vector3f var11 = this.j.transform(new Vector3f((float)var7.x, (float)var7.y, (float)var7.z));
      Vec3 var12 = new Vec3(var11.x, var11.y, var11.z);
      double var13 = Math.abs(var12.dot(this.G));
      if (var6 == 0) {
         label49:
         if (!this.R) {
            String var15 = this.B;
            byte var16 = -1;
            var10000 = var15.hashCode();
            label101:
            if (var6 == 0) {
               switch (var10000) {
                  case 68884316:
                     var10000 = (com.larpclient.DecompiledValues.integer(var15.equals("Glass")));
                     if (var6 != 0) {
                        break label101;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var16 = 0;
                     if (var6 == 0) {
                        break;
                     }
                  case -1582753002:
                     var10000 = (com.larpclient.DecompiledValues.integer(var15.equals("Crystal")));
                     if (var6 != 0) {
                        break label101;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var16 = 1;
                     if (var6 == 0) {
                        break;
                     }
                  case 2225280:
                     var10000 = (com.larpclient.DecompiledValues.integer(var15.equals("Gold")));
                     if (var6 != 0) {
                        break label101;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var16 = 2;
                     if (var6 == 0) {
                        break;
                     }
                  case 416515707:
                     var10000 = (com.larpclient.DecompiledValues.integer(var15.equals("Obsidian")));
                     if (var6 != 0) {
                        break label101;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var16 = 3;
                     if (var6 == 0) {
                        break;
                     }
                  case 2577013:
                     var10000 = (com.larpclient.DecompiledValues.integer(var15.equals("Silk")));
                     if (var6 != 0) {
                        break label101;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var16 = 4;
                     if (var6 == 0) {
                        break;
                     }
                  case 2080120488:
                     var10000 = (com.larpclient.DecompiledValues.integer(var15.equals("Energy")));
                     if (var6 != 0) {
                        break label101;
                     }

                     if (var10000 != 0) {
                        var16 = 5;
                     }
               }

               var10000 = var16;
            }

            label67: {
               label66: {
                  label65: {
                     label64: {
                        label63: {
                           if (var6 == 0) {
                              switch (var10000) {
                                 case 0:
                                    var10000 = gb.b(gb.o(var10, -1, 0.18 * Math.pow(1.0 - var13, 3.0)), 0.32 + 0.68 * Math.pow(1.0 - var13, 2.0));
                                    break;
                                 case 1:
                                    break label63;
                                 case 2:
                                    break label64;
                                 case 3:
                                    break label65;
                                 case 4:
                                    break label66;
                                 case 5:
                                    break label67;
                                 default:
                                    break label49;
                              }
                           }

                           var10 = var10000;
                           if (var6 == 0) {
                              break label49;
                           }
                        }

                        var10 = gb.o(var10, gb.n(-1, (var10 >>> 24) / 255.0), 0.35 * Math.pow(1.0 - var13, 4.0));
                        if (var6 == 0) {
                           break label49;
                        }
                     }

                     var10 = gb.o(
                        var10, gb.n(-4683, (var10 >>> 24) / 255.0), 0.65 * Math.pow(Math.max(0.0, var12.dot(new Vec3(-0.35, 0.8, 0.45).normalize())), 16.0)
                     );
                     if (var6 == 0) {
                        break label49;
                     }
                  }

                  var10 = gb.o(var10, gb.n(-7301451, (var10 >>> 24) / 255.0), 0.3 * Math.pow(var13, 28.0));
                  if (var6 == 0) {
                     break label49;
                  }
               }

               var10 = gb.o(var10, gb.n(-5893, (var10 >>> 24) / 255.0), 0.3 * Math.pow(1.0 - var13, 2.0));
               if (var6 == 0) {
                  break label49;
               }
            }

            var10 = gb.o(var5, gb.n(-1, (var5 >>> 24) / 255.0), 0.16 + 0.2 * Math.pow(1.0 - var13, 2.0));
         }

         this.L(var1.x, var1.y, var1.z, var10);
         this.L(var2.x, var2.y, var2.z, var10);
         this.L(var3.x, var3.y, var3.z, var10);
         this.L(var4.x, var4.y, var4.z, var10);
      }
   }

   public void K(Vec3 var1, Vec3 var2, Vec3 var3, int var4) {
      this.M(var1, var2, var3, var3, var4);
   }

   public void W(double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      byte var15 = 10;
      byte var16 = 20;
      int var17 = 0;
      int var14 = ((mu.a)null).w;

      while (var17 < var15) {
         int var18 = 0;

         while (true) {
            if (var18 < var16) {
               double var19 = Math.PI * var17 / var15;
               double var21 = Math.PI * (var17 + 1) / var15;
               double var23 = (Math.PI * 2) * var18 / var16;
               if (var14 != 0) {
                  break;
               }

               double var25 = (Math.PI * 2) * (var18 + 1) / var16;
               this.M(
                  G(var1, var3, var5, var7, var9, var11, var19, var23),
                  G(var1, var3, var5, var7, var9, var11, var21, var23),
                  G(var1, var3, var5, var7, var9, var11, var21, var25),
                  G(var1, var3, var5, var7, var9, var11, var19, var25),
                  var13
               );
               var18++;
               if (var14 == 0) {
                  continue;
               }
            }

            var17++;
            break;
         }

         if (var14 != 0) {
            break;
         }
      }
   }

   private static Vec3 G(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14) {
      return new Vec3(var0 + var6 * Math.sin(var12) * Math.cos(var14), var2 + var8 * Math.cos(var12), var4 + var10 * Math.sin(var12) * Math.sin(var14));
   }

   public void B(double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      Vec3[] var15 = new Vec3[8];
      int var16 = 0;
      int var14 = ((mu.a)null).w;

      while (var16 < 8) {
         var15[var16] = new Vec3(var1 + ((var16 & 1) == 0 ? -var7 : var7), var3 + ((var16 & 2) == 0 ? -var9 : var9), var5 + ((var16 & 4) == 0 ? -var11 : var11));
         var16++;
         if (var14 != 0) {
            break;
         }
      }

      int[][] var21 = new int[][]{{0, 2, 3, 1}, {4, 5, 7, 6}, {0, 4, 6, 2}, {1, 3, 7, 5}, {0, 1, 5, 4}, {2, 6, 7, 3}};

      for (int[] var20 : var21) {
         this.M(var15[var20[0]], var15[var20[1]], var15[var20[2]], var15[var20[3]], var13);
         if (var14 != 0) {
            break;
         }
      }
   }

   public void P(double var1, double var3, double var5, double var7, int var9) {
      int var11 = 0;
      int var10 = ((mu.a)null).w;

      while (var11 < 8) {
         double var12 = var7 + var11 * Math.PI / 4.0;
         double var14 = var7 + (var11 + 1) * Math.PI / 4.0;
         Vec3 var16 = new Vec3(Math.cos(var12) * var1, 0.0, Math.sin(var12) * var1);
         Vec3 var17 = new Vec3(Math.cos(var14) * var1, 0.0, Math.sin(var14) * var1);
         this.K(new Vec3(0.0, var3, 0.0), var17, var16, var9);
         this.K(new Vec3(0.0, -var5, 0.0), var16, var17, var9);
         var11++;
         if (var10 != 0) {
            break;
         }
      }
   }

   public void C(double var1, double var3, Quaternionf var5, int var6) {
      int var8 = 0;
      int var7 = ((mu.a)null).w;

      while (var8 < 48) {
         double var9 = (Math.PI * 2) * var8 / 48.0;
         double var11 = (Math.PI * 2) * (var8 + 1) / 48.0;
         this.M(y(var1 - var3, var9, var5), y(var1 + var3, var9, var5), y(var1 + var3, var11, var5), y(var1 - var3, var11, var5), var6);
         var8++;
         if (var7 != 0) {
            break;
         }
      }
   }

   private static Vec3 y(double var0, double var2, Quaternionf var4) {
      Vector3f var5 = var4.transform(new Vector3f((float)(Math.cos(var2) * var0), 0.0F, (float)(Math.sin(var2) * var0)));
      return new Vec3(var5.x, var5.y, var5.z);
   }

   public void P(Vec3 var1, Vec3 var2, double var3, double var5, int var7) {
      int var10000 = ((mu.a)null).w;
      Vec3 var9 = var2.subtract(var1).normalize();
      int var8 = var10000;
      Vec3 var10001 = var9;
      if (var8 == 0) {
         var10001 = Math.abs(var9.y) > 0.9 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0);
      }

      Vec3 var10 = var9.cross(var10001).normalize();
      Vec3 var11 = var9.cross(var10).normalize();
      int var12 = 0;

      while (var12 < 8) {
         double var13 = var12 * Math.PI / 4.0;
         double var15 = (var12 + 1) * Math.PI / 4.0;
         Vec3 var17 = var10.scale(Math.cos(var13)).add(var11.scale(Math.sin(var13)));
         Vec3 var18 = var10.scale(Math.cos(var15)).add(var11.scale(Math.sin(var15)));
         this.M(var1.add(var17.scale(var3)), var2.add(var17.scale(var5)), var2.add(var18.scale(var5)), var1.add(var18.scale(var3)), var7);
         var12++;
         if (var8 != 0) {
            break;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
