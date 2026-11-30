package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class r {
   public static final int G = 15;
   public static final int j = 30;
   public static final int A = 3;
   private static  int[] x;
   private static  String[][] e;
   private static  String[] a;
   private static  String[] b;

   private r() {
   }

   public static List<String> B() {
      char[] var11 = null;
      char[] var13 = null;
      int var17 = 0;
      byte var1 = 15;
      int var10000 = (r0.R ? 1 : 0);
      ArrayList var2 = new ArrayList(15);
      boolean var0 = (boolean)(var10000 != 0);
      int var3 = 0;

      while (var3 < 15) {
         int var4 = var1 - 1 - var3;
         int var5 = var1 + var3;
         char[] var6 = new char[var5 + 1];
         Arrays.fill(var6, ' ');
         int var7 = var4 + 1;

         int var10001;
         byte var10002;
         while (true) {
            if (var7 < var5) {
               var11 = var6;
               var10001 = var7;
               var10002 = 43;
               if (var0) {
                  break;
               }

               var6[var7] = '+';
               var7++;
               if (!var0) {
                  continue;
               }
            }

            var6[var4] = '/';
            var11 = var6;
            var10001 = var5;
            var10002 = 92;
            break;
         }

         var11[var10001] = (char)var10002;
         var10000 = var3;
         label93:
         if (!var0) {
            if (var3 >= 4) {
               var10000 = var3;
               if (var0) {
                  break label93;
               }

               if (var3 <= 8) {
                  var10001 = 7;
                  var10002 = var3;
                  if (!var0) {
                     var10001 = 7 + var3;
                     var10002 = var3 < 8 ? 92 : 46;
                  }

                  var6[var10001] = (char)var10002;
               }
            }

            var10000 = var3;
         }

         if (!var0) {
            if (var10000 == 10) {
               var7 = var1 - 2;

               while (true) {
                  if (var7 < var1 + 2) {
                     var13 = var6;
                     var10001 = var7;
                     var17 = 45;
                     if (var0) {
                        break;
                     }

                     var6[var7] = '-';
                     var7++;
                     if (!var0) {
                        continue;
                     }
                  }

                  var6[var1 - 3] = '.';
                  var13 = var6;
                  var10001 = var1 + 2;
                  var17 = 46;
                  break;
               }

               var13[var10001] = (char)var17;
            }

            var10000 = var3;
         }

         if (!var0) {
            var10000 = var10000 >= 11 ? var3 - 8 : 0;
         }

         var7 = var10000;
         if (!var0) {
            if (var7 > 0) {
               int var8 = var1 - var7;

               while (true) {
                  if (var8 < var1 + var7) {
                     var6[var8] = ' ';
                     if (var0) {
                        break;
                     }

                     var8++;
                     if (!var0) {
                        continue;
                     }
                  }

                  var6[var1 - var7 - 1] = '/';
                  break;
               }

               var6[var1 + var7] = '\\';
            }

            var2.add(new String(var6));
            var3++;
         }

         if (var0) {
            break;
         }
      }

      return var2;
   }

   public static List<ko> a(String var0, String var1) {
      ArrayList var3 = new ArrayList();
      var3.add(new ko().b(var0, 1).b("@", -2893858).b(var1, 1));
      var3.add(ko.A("-".repeat(var0.length() + 1 + var1.length()), -2893858));
      String[][] var4 = e;
      int var5 = var4.length;
      boolean var2 = r0.R;
      int var6 = 0;

      ArrayList var10000;
      while (true) {
         if (var6 < var5) {
            String[] var7 = var4[var6];
            var10000 = var3;
            if (var2) {
               break;
            }

            var3.add(new ko().b(var7[0], 1).b(": " + var7[1], -2893858));
            var6++;
            if (!var2) {
               continue;
            }

            Module.Z = !Module.Z;
         }

         var3.add(ko.S());
         var3.add(Q(0));
         var3.add(Q(8));
         var10000 = var3;
         break;
      }

      return var10000;
   }

   public static List<ko> k(String var0, String var1) {
      int var10000 = (r0.R ? 1 : 0);
      List var3 = B();
      boolean var2 = (boolean)(var10000 != 0);
      List var4 = a(var0, var1);
      ArrayList var5 = new ArrayList();
      int var6 = 0;

      while (true) {
         if (var6 < Math.max(var3.size(), var4.size())) {
            ko var7 = new ko();
            if (var2) {
               break;
            }

            var10000 = var6;
            if (!var2) {
               if (var6 < var3.size()) {
                  var7.b((String)var3.get(var6), 1);
               }

               var10000 = var6;
            }

            if (!var2) {
               if (var10000 < var4.size()) {
                  var7.f(33, -2893858).R((ko)var4.get(var6));
               }

               var5.add(var7);
            }

            var6++;
            if (!var2) {
               continue;
            }
         }

         var5.add(ko.S());
         break;
      }

      return var5;
   }

   private static ko Q(int var0) {
      com.larpclient.ko var4 = null;
      boolean var10000 = r0.R;
      ko var2 = new ko();
      boolean var1 = var10000;
      int var3 = var0;

      while (true) {
         if (var3 < var0 + 8) {
            var4 = var2;
            if (var1) {
               break;
            }

            var2.e(a(-23906, 10495), -2893858, x[var3]);
            var3++;
            if (!var1) {
               continue;
            }
         }

         var4 = var2;
         break;
      }

      return var4;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
