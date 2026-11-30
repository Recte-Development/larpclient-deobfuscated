package com.larpclient;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class q {
   public static final int A = 1024;
   private static  String[] a;
   private static  String[] b;

   public static q.z R(InputStream var0) throws IOException {
      int var11 = 0;
      float var14 = 0;
      int var1 = ((mu.a)null).w;
      if (var0 == null) {
         throw new IOException("Bitcoin mesh missing");
      }

      DataInputStream var2 = new DataInputStream(var0);
      DataInputStream var10000 = var2;
      if (var1 == 0) {
         if (var2.readInt() != 1112818481) {
            throw new IOException("Invalid Bitcoin mesh header");
         }

         var10000 = var2;
      }

      int var3 = var10000.readInt();
      int var10 = var3;
      if (var1 == 0) {
         if (var3 < 3) {
            throw new IOException("Invalid Bitcoin triangle budget");
         }

         var10 = var3;
      }

      label125: {
         if (var1 == 0) {
            if (var10 > 3072) {
               throw new IOException("Invalid Bitcoin triangle budget");
            }

            var11 = var3;
            if (var1 != 0) {
               break label125;
            }

            var10 = var3 % 3;
         }

         if (var10 != 0) {
            throw new IOException("Invalid Bitcoin triangle budget");
         }

         var11 = var3 * 5;
      }

      float[] var4 = new float[var11];
      int[] var5 = new int[var3];
      int var6 = 0;

      while (var6 < var3) {
         if (var1 != 0) {
            return new q.z(var4, var5);
         }

         int var7 = 0;

         label94: {
            while (var7 < 5) {
               var10000 = var2;
               if (var1 != 0) {
                  break label94;
               }

               float var8 = var2.readFloat();
               int var13 = (com.larpclient.DecompiledValues.integer(Float.isFinite(var8)));
               if (var1 == 0) {
                  if (var13 == 0) {
                     throw new IOException("Invalid Bitcoin " + (var7 < 3 ? "coordinate" : "texture coordinate"));
                  }

                  var13 = var7;
               }

               label83: {
                  float var10001;
                  label130: {
                     if (var1 == 0) {
                        if (var13 < 3) {
                           if (Math.abs(var8) > 0.5F) {
                              throw new IOException("Invalid Bitcoin " + (var7 < 3 ? "coordinate" : "texture coordinate"));
                           }
                           break label83;
                        }

                        var14 = var8;
                        var10001 = 0.0F;
                        if (var1 != 0) {
                           break label130;
                        }

                        float var15;
                        var13 = (var15 = var8 - 0.0F) == 0.0F ? 0 : (var15 < 0.0F ? -1 : 1);
                     }

                     if (var13 < 0) {
                        throw new IOException("Invalid Bitcoin " + (var7 < 3 ? "coordinate" : "texture coordinate"));
                     }

                     var14 = var8;
                     var10001 = 1.0F;
                  }

                  if (var14 > var10001) {
                     throw new IOException("Invalid Bitcoin " + (var7 < 3 ? "coordinate" : "texture coordinate"));
                  }
               }

               var4[var6 * 5 + var7] = var8;
               var7++;
               if (var1 != 0) {
                  break;
               }
            }

            var10000 = var2;
         }

         var7 = var10000.readInt();
         if (var1 == 0) {
            if (var7 >>> 24 != 255) {
               throw new IOException("Bitcoin mesh must be opaque");
            }

            var5[var6] = var7;
            var6++;
         }

         if (var1 != 0) {
            break;
         }
      }

      if (var2.read() != -1) {
         throw new IOException("Unexpected Bitcoin mesh trailer");
      } else {
         return new q.z(var4, var5);
      }
   }

   private q() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record z(float[] vertices, int[] colors) {
      public int triangles() {
         return this.colors.length / 3;
      }
   }
}
