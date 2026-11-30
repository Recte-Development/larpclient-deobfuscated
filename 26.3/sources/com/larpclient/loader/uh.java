package com.larpclient.loader;

import java.io.IOException;
import java.io.InputStream;

public interface uh {
   int w = 32;

   static int[] o(uh var0) throws IOException {
      String var2 = "/assets/larp-client/models/prism/";
      int var1 = fw.x;
      InputStream var3 = uh.class.getResourceAsStream(var2 + "mesh.bin");

      int[] var5;
      InputStream var11;
      label77: {
         try {
            InputStream var4 = uh.class.getResourceAsStream(var2 + "palette.png");

            try {
               var11 = var3;
               if (var1 == 0) {
                  if (var3 == null) {
                     throw new IOException("Bundled Prism artwork is missing");
                  }

                  var11 = var4;
               }

               if (var11 == null) {
                  throw new IOException("Bundled Prism artwork is missing");
               }

               var5 = var0.compose(var3, var4);
            } catch (Throwable var9) {
               if (var1 == 0 && var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                  }
               }

               throw var9;
            }

            var11 = var4;
            if (var1 != 0) {
               break label77;
            }

            if (var4 != null) {
               var4.close();
            }
         } catch (Throwable var10) {
            if (var1 == 0 && var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var7) {
                  var10.addSuppressed(var7);
               }
            }

            throw var10;
         }

         var11 = var3;
      }

      if (var1 == 0) {
         if (var11 == null) {
            return var5;
         }

         var11 = var3;
      }

      var11.close();
      return var5;
   }

   int[] compose(InputStream var1, InputStream var2) throws IOException;
}
