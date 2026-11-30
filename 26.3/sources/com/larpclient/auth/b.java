package com.larpclient.auth;

import com.sun.jna.LastErrorException;
import java.io.IOException;
import java.nio.file.FileSystemException;

final class b extends IOException {
   private final b.e C;
   private final String q;

   b(b.e var1, String var2, String var3, Throwable var4) {
      super(var2, var4);
      boolean var10000 = l.v;
      this.C = var1;
      boolean var5 = var10000;
      String var10001 = var3;
      if (!var5) {
         var10001 = var3 == null ? "" : var3;
      }

      this.q = var10001;
   }

   b(b.e var1, String var2) {
      this(var1, var2, "", null);
   }

   static b.e u(Throwable var0) {
      int var2 = 0;
      boolean var1 = l.v;
      Throwable var3 = var0;

      while (var3 != null) {
         Throwable var5;
         label42: {
            int var10000 = var2;
            if (!var1) {
               var2++;
               if (var10000 >= 16) {
                  break;
               }

               var5 = var3;
               if (var1) {
                  break label42;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(var3 instanceof b));
            }

            if (var10000 != 0) {
               b var4 = (b)var3;
               return var4.C;
            }

            var5 = var3;
         }

         if (!var1) {
            if (var5 instanceof FileSystemException) {
               return b.e.B;
            }

            var5 = var3.getCause();
         }

         var3 = var5;
         if (var1) {
            break;
         }
      }

      return b.e.U;
   }

   static String D(Throwable var0) {
      String var10 = null;
      int var2 = 0;
      Throwable var3 = var0;
      boolean var1 = l.v;

      while (var3 != null) {
         Throwable var8;
         label75: {
            int var10000 = var2;
            if (!var1) {
               var2++;
               if (var10000 >= 16) {
                  break;
               }

               var8 = var3;
               if (var1) {
                  break label75;
               }

               var10000 = (com.larpclient.DecompiledValues.integer(var3 instanceof b));
            }

            if (var10000 != 0) {
               b var4 = (b)var3;
               return var4.q;
            }

            var8 = var3;
         }

         if (!var1) {
            if (var8 instanceof FileSystemException) {
               FileSystemException var7;
               label46: {
                  var7 = (FileSystemException)var3;
                  var8 = var7;
                  if (!var1) {
                     if (var7.getFile() == null) {
                        var10 = "";
                        break label46;
                     }

                     var8 = var7;
                  }

                  var10 = var8.getFile();
               }

               String var5 = var10;
               String var6 = var5.substring(Math.max(var5.lastIndexOf(47), var5.lastIndexOf(92)) + 1);
               String var11 = var7.getClass().getSimpleName();
               String var10001 = var6;
               if (!var1) {
                  if (var6.isEmpty()) {
                     return var11 + "";
                  }

                  var10001 = var6;
               }

               return var11 + " on " + var10001;
            }

            var8 = var3.getCause();
         }

         var3 = var8;
         if (var1) {
            break;
         }
      }

      Throwable var12 = var0;
      if (!var1) {
         if (var0 == null) {
            return "";
         }

         var12 = var0;
      }

      return var12.getClass().getSimpleName();
   }

   static String Q(Throwable var0) {
      boolean var1 = l.v;
      Throwable var10000 = var0;
      if (!var1) {
         if (var0 instanceof RuntimeException) {
            if (var1) {
               return var0.getClass().getSimpleName();
            }

            if (var0 instanceof LastErrorException var2) {
               return "OS error " + var2.getErrorCode();
            }
         }

         var10000 = var0;
      }

      return var10000.getClass().getSimpleName();
   }

   enum e {
      B(),
      f(),
      F(),
      y(),
      U();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
