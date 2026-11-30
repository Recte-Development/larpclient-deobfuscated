package com.larpclient.loader.features.q7;

import com.larpclient.loader.uh;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.MemoryCacheImageInputStream;

public final class j implements uh {
   private static final int g = 4;
   private static final int M = 8192;
   public static boolean j;
   public static boolean t;
   private static  String[] a;
   private static  String[] b;

   public int[] compose(InputStream var1, InputStream var2) throws IOException {
      boolean var10000 = t;
      Path2D var4 = B(var1);
      BufferedImage var5 = N(var2);
      int[] var6 = new int[1024];
      int var7 = 0;
      boolean var3 = var10000;

      while (var7 < 32) {
         int var8 = 0;

         while (true) {
            if (var8 < 32) {
               int var9 = 0;
               if (var3) {
                  break;
               }

               int var10 = 0;

               label61: {
                  while (var10 < 4) {
                     if (var3) {
                        break label61;
                     }

                     int var11 = 0;

                     while (true) {
                        if (var11 < 4) {
                           if (var3) {
                              break;
                           }

                           if (var4.contains(var8 + (var11 + 0.5) / 4.0, var7 + (var10 + 0.5) / 4.0)) {
                              var9++;
                           }

                           var11++;
                           if (!var3) {
                              continue;
                           }

                           j = !j;
                        }

                        var10++;
                        break;
                     }

                     if (var3) {
                        break;
                     }
                  }

                  var10 = var5.getRGB(var8, var7);
               }

               int var12 = ((var10 >>> 24) * var9 + 8) / 16;
               var6[var7 * 32 + var8] = var12 << 24 | var10 & 16777215;
               var8++;
               if (!var3) {
                  continue;
               }
            }

            var7++;
            break;
         }

         if (var3) {
            break;
         }
      }

      return var6;
   }

   private static Path2D B(InputStream var0) throws IOException {
      Double var8 = null;
      int var10000 = (t ? 1 : 0);
      DataInputStream var2 = new DataInputStream(var0);
      boolean var1 = (var10000 != 0);
      DataInputStream var6 = var2;
      if (!var1) {
         if (var2.readInt() != 1347572557) {
            throw new IOException("Invalid Prism mesh");
         }

         var6 = var2;
      }

      int var3 = var6.readUnsignedByte();
      var10000 = var3;
      if (!var1) {
         if (var3 < 1) {
            throw new IOException("Unexpected Prism triangle count");
         }

         var10000 = var3;
      }

      if (var10000 <= 16) {
         Double var4 = new Double();
         int var5 = 0;

         while (true) {
            if (var5 < var3) {
               var4.moveTo(O(var2), O(var2));
               var4.lineTo(O(var2), O(var2));
               var8 = var4;
               if (var1) {
                  break;
               }

               var4.lineTo(O(var2), O(var2));
               var4.closePath();
               var5++;
               if (!var1) {
                  continue;
               }
            }

            if (var2.read() != -1) {
               throw new IOException("Trailing Prism mesh data");
            }

            var8 = var4;
            break;
         }

         return var8;
      } else {
         throw new IOException("Unexpected Prism triangle count");
      }
   }

   private static int O(DataInputStream var0) throws IOException {
      int var10000 = (t ? 1 : 0);
      int var2 = var0.readUnsignedByte();
      boolean var1 = (var10000 != 0);
      var10000 = var2;
      if (!var1) {
         if (var2 > 32) {
            throw new IOException("Prism mesh coordinate is out of bounds");
         }

         var10000 = var2;
      }

      return var10000;
   }

   private static BufferedImage N(InputStream var0) throws IOException {
      boolean var10000 = t;
      byte[] var2 = var0.readNBytes(8193);
      boolean var1 = var10000;

      try (MemoryCacheImageInputStream var3 = new MemoryCacheImageInputStream(new ByteArrayInputStream(var2))) {
         if (var2.length > 8192) {
            throw new IOException("Prism palette is too large");
         }

         Iterator var4 = ImageIO.getImageReaders(var3);
         ImageReader var21 = var4;
         if (!var1) {
            if (!var4.hasNext()) {
               throw new IOException("Unsupported Prism palette");
            }

            var21 = (ImageReader)var4.next();
         }

         ImageReader var5 = var21;

         try {
            var5.setInput(var3, true, true);
            var21 = var5;
            if (!var1) {
               if (!var5.getFormatName().equalsIgnoreCase("png")) {
                  throw new IOException("Unexpected Prism palette size or format");
               }

               var21 = var5;
            }

            int var23 = var21.getWidth(0);
            if (!var1) {
               if (var23 != 32) {
                  throw new IOException("Unexpected Prism palette size or format");
               }

               if (var1) {
                  return var5.read(0);
               }

               var23 = var5.getHeight(0);
            }

            if (var23 != 32) {
               throw new IOException("Unexpected Prism palette size or format");
            } else {
               return var5.read(0);
            }
         } finally {
            var5.dispose();
         }
      } finally {
         Arrays.fill(var2, (byte)0);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
