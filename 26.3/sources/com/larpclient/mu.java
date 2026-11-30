package com.larpclient;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class mu {
   public static final int a = 3000;
   private static  String[] b;
   private static  String[] c;

   public static mu.a k(InputStream var0) throws IOException {
      int var16 = 0;
      float var17 = 0;

      int var12 = 0;
      float var14 = 0;
      int var15 = 0;
      int var1 = ((mu.a)null).w;
      if (var0 == null) {
         throw new IOException("Sahur mesh missing");
      }

      DataInputStream var2 = new DataInputStream(var0);
      DataInputStream var10000 = var2;
      if (var1 == 0) {
         if (var2.readInt() != 1396787249) {
            throw new IOException("Invalid Sahur mesh header");
         }

         var10000 = var2;
      }

      int var3 = var10000.readInt();
      int var11 = var3;
      if (var1 == 0) {
         if (var3 < 3) {
            throw new IOException("Invalid Sahur triangle budget");
         }

         var11 = var3;
      }

      byte var10001;
      label152: {
         if (var1 == 0) {
            if (var11 > 9000) {
               throw new IOException("Invalid Sahur triangle budget");
            }

            var12 = var3;
            var10001 = 3;
            if (var1 != 0) {
               break label152;
            }

            var11 = var3 % 3;
         }

         if (var11 != 0) {
            throw new IOException("Invalid Sahur triangle budget");
         }

         var12 = var3;
         var10001 = 5;
      }

      float[] var4 = new float[var12 * var10001];
      int[] var5 = new int[var3];
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.NEGATIVE_INFINITY;
      int var8 = 0;

      label126: {
         while (true) {
            if (var8 < var3) {
               if (var1 != 0) {
                  break;
               }

               int var9 = 0;

               label157: {
                  while (true) {
                     if (var9 < 5) {
                        float var10 = var2.readFloat();
                        if (var1 != 0) {
                           break;
                        }

                        int var13 = (com.larpclient.DecompiledValues.integer(Float.isFinite(var10)));
                        if (var1 == 0) {
                           if (var13 == 0) {
                              throw new IOException("Invalid Sahur " + (var9 < 3 ? "coordinate" : "texture coordinate"));
                           }

                           var13 = var9;
                        }

                        label159: {
                           label160: {
                              label161: {
                                 label162: {
                                    if (var1 == 0) {
                                       if (var13 < 3) {
                                          float var18;
                                          var15 = (var18 = Math.abs(var10) - 0.5F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
                                          if (var1 != 0) {
                                             break label160;
                                          }

                                          if (var15 > 0) {
                                             throw new IOException("Invalid Sahur " + (var9 < 3 ? "coordinate" : "texture coordinate"));
                                          }
                                          break label161;
                                       }

                                       var14 = var10;
                                       var17 = 0.0F;
                                       if (var1 != 0) {
                                          break label162;
                                       }

                                       float var19;
                                       var13 = (var19 = var10 - 0.0F) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
                                    }

                                    if (var13 < 0) {
                                       throw new IOException("Invalid Sahur " + (var9 < 3 ? "coordinate" : "texture coordinate"));
                                    }

                                    var14 = var10;
                                    var17 = 1.0F;
                                 }

                                 float var20;
                                 var15 = (var20 = var14 - var17) == 0.0F ? 0 : (var20 < 0.0F ? -1 : 1);
                                 if (var1 != 0) {
                                    break label160;
                                 }

                                 if (var15 > 0) {
                                    throw new IOException("Invalid Sahur " + (var9 < 3 ? "coordinate" : "texture coordinate"));
                                 }
                              }

                              var4[var8 * 5 + var9] = var10;
                              if (var1 != 0) {
                                 break label159;
                              }

                              var15 = var9;
                           }

                           if (var15 == 1) {
                              var6 = Math.min(var6, var10);
                              var7 = Math.max(var7, var10);
                           }

                           var9++;
                        }

                        if (var1 == 0) {
                           continue;
                        }
                     }

                     var9 = var2.readInt();
                     if (var1 != 0) {
                        break label157;
                     }
                     break;
                  }

                  if (var9 >>> 24 != 255) {
                     throw new IOException("Sahur mesh must be opaque");
                  }

                  var5[var8] = var9;
                  var8++;
               }

               if (var1 == 0) {
                  continue;
               }
            }

            var16 = var2.read();
            if (var1 != 0) {
               break label126;
            }

            if (var16 != -1) {
               throw new IOException("Unexpected Sahur mesh trailer");
            }
            break;
         }

         float var21;
         var16 = (var21 = var7 - var6 - 0.001F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
      }

      if (var16 < 0) {
         throw new IOException("Invalid Sahur height");
      } else {
         return new mu.a(var4, var5, var6, var7 - var6);
      }
   }

   private mu() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record a(float[] vertices, int[] colors, float minimumY, float height) {
      public static int w;

      public int triangles() {
         return this.colors.length / 3;
      }
   }
}
