package com.larpclient;

import com.larpclient.module.Module;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public final class bl {
   private static  String[] a;
   private static  String[] b;

   private bl() {
   }

   private static String n(String var0) {
      StringBuilder var1 = new StringBuilder();
      var0.toLowerCase(Locale.ROOT).codePoints().filter(Character::isLetterOrDigit).forEach(var1::appendCodePoint);
      return var1.toString();
   }

   private static String K(String var0) {
      StringBuilder var2 = new StringBuilder();
      int var3 = 1;
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      int[] var4 = var0.codePoints().toArray();
      int var5 = var4.length;
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      int var6 = 0;

      while (var6 < var5) {
         label49: {
            int var7 = var4[var6];
            var10000 = var7;
            if (!var1) {
               if (!Character.isLetterOrDigit(var7)) {
                  var3 = 1;
                  if (!var1) {
                     break label49;
                  }
               }

               var10000 = var3;
            }

            label34: {
               label33: {
                  label32: {
                     if (!var1) {
                        if (var10000 != 0) {
                           break label32;
                        }

                        var10000 = var7;
                        if (var1) {
                           break label34;
                        }

                        var10000 = (com.larpclient.DecompiledValues.integer(Character.isUpperCase(var7)));
                     }

                     if (var10000 == 0) {
                        break label33;
                     }
                  }

                  var2.appendCodePoint(Character.toLowerCase(var7));
               }

               var10000 = 0;
            }

            var3 = var10000;
         }

         var6++;
         if (var1) {
            break;
         }
      }

      return var2.toString();
   }

   public static int f(Module var0, String var1) {
      int var6 = 0;
      boolean var2 = mz.Y;
      Module var10000 = var0;
      if (!var2) {
         if (var0 instanceof sz) {
            return Math.min(W("Sky Shader", var1), Math.min(W("CustomSky", var1), W("Sky", var1)));
         }

         var10000 = var0;
      }

      int var3 = Math.min(W(var10000.getDisplayName(), var1), W(var0.getName(), var1));
      Iterator var4 = var0.getSearchAliases().iterator();

      while (true) {
         if (var4.hasNext()) {
            String var5 = (String)var4.next();
            var6 = var3;
            if (var2) {
               break;
            }

            var3 = Math.min(var3, W(var5, var1));
            if (!var2) {
               continue;
            }
         }

         var6 = var3;
         break;
      }

      return var6;
   }

   private static int W(String var0, String var1) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      String var3 = n(var1);
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);
      String var4 = n(var0);
      String var8 = var3;
      if (!var2) {
         if (var3.isEmpty()) {
            return Integer.MAX_VALUE;
         }

         var8 = var4;
      }

      if (!var2) {
         if (var8.startsWith(var3)) {
            return 0;
         }

         var8 = var3;
      }

      label100: {
         String var10001;
         label101: {
            if (!var2) {
               if (var8.length() >= 2) {
                  var8 = K(var0);
                  var10001 = var3;
                  if (var2) {
                     break label101;
                  }

                  if (var8.equals(var3)) {
                     return 2;
                  }
               }

               var8 = var4;
            }

            if (var2) {
               break label100;
            }

            var10001 = var3;
         }

         if (var8.contains(var10001)) {
            return 3;
         }

         var8 = var3;
      }

      var10000 = var8.length();
      if (!var2) {
         label79:
         if (var10000 >= 3) {
            String var10 = var3;
            if (!var2) {
               if (var3.length() > 64) {
                  break label79;
               }

               var10 = var3;
            }

            var10000 = var10.length();
            if (!var2) {
               var10000 = var10000 >= 7 ? 2 : 1;
            }

            int var5 = var10000;
            int var6 = var5 + 1;
            int var7 = Math.max(1, var3.length() - var5);

            while (true) {
               if (var7 <= Math.min(var4.length(), var3.length() + var5)) {
                  var6 = Math.min(var6, H(var3, var4.substring(0, var7)));
                  if (var2) {
                     break;
                  }

                  var7++;
                  if (!var2) {
                     continue;
                  }
               }

               if (var2) {
                  return var6;
               }

               if (var6 <= var5) {
                  return 10 + var6;
               }
               break;
            }

            return Integer.MAX_VALUE;
         }

         var10000 = Integer.MAX_VALUE;
      }

      return var10000;
   }

   private static int H(String var0, String var1) {
      int[][] var3 = new int[var0.length() + 1][var1.length() + 1];
      int var4 = 0;
      boolean var2 = mz.Y;

      int[] var10000;
      int var10001;
      while (true) {
         if (var4 <= var0.length()) {
            var10000 = var3[var4];
            var10001 = 0;
            if (var2) {
               break;
            }

            var10000[0] = var4++;
            if (!var2) {
               continue;
            }
         }

         var4 = 0;

         while (var4 <= var1.length()) {
            var10000 = var3[0];
            if (var2) {
               return var10000[var4];
            }

            var10000[var4] = var4++;
            if (var2) {
               break;
            }
         }

         var4 = 1;

         while (var4 <= var0.length()) {
            if (var2) {
               return 1;
            }

            int var5 = 1;

            label74: {
               while (var5 <= var1.length()) {
                  if (var2) {
                     break label74;
                  }

                  var10000 = var3[var4];
                  int var10002 = var3[var4 - 1][var5] + 1;
                  int var10003 = var3[var4][var5 - 1];
                  int var10004 = 1;
                  if (!var2) {
                     var10002 = Math.min(var10002, var10003 + 1);
                     var10003 = var3[var4 - 1][var5 - 1];
                     var10004 = var0.charAt(var4 - 1) == var1.charAt(var5 - 1) ? 0 : 1;
                  }

                  var10000[var5] = Math.min(var10002, var10003 + var10004);
                  if (!var2) {
                     label67:
                     if (var4 > 1) {
                        int var10 = var5;
                        if (!var2) {
                           if (var5 <= 1) {
                              break label67;
                           }

                           var10 = var0.charAt(var4 - 1);
                        }

                        String var11 = var1;
                        var10002 = var5 - 2;
                        if (!var2) {
                           if (var10 != var1.charAt(var10002)) {
                              break label67;
                           }

                           var10 = var0.charAt(var4 - 2);
                           var11 = var1;
                           var10002 = var5 - 1;
                        }

                        if (var10 == var11.charAt(var10002)) {
                           var3[var4][var5] = Math.min(var3[var4][var5], var3[var4 - 2][var5 - 2] + 1);
                        }
                     }

                     var5++;
                  }

                  if (var2) {
                     break;
                  }
               }

               var4++;
            }

            if (var2) {
               break;
            }
         }

         var10000 = var3[var0.length()];
         var10001 = var1.length();
         break;
      }

      return var10000[var10001];
   }

   public static List<String> E(List<Module> var0, String var1) {
      boolean var2 = mz.Y;
      boolean var10000 = var1.isBlank();

      record Ranked(Module module, int rank) {
      }

      if (!var2) {
         if (var10000) {
            return List.of();
         }

         Stream var3 = var0.stream();
         if (var2) {
            return var3.toList();
         }

         var10000 = var3.anyMatch(var1x -> var1x.getDisplayName().equalsIgnoreCase(var1.trim()));
      }

      return var10000
         ? List.of()
         : var0.stream()
            .map(var1x -> new Ranked(var1x, f(var1x, var1)))
            .filter(var0x -> {
               boolean var1x = mz.Y;
               int var10000x = var0x.rank();
               if (!var1x) {
                  var10000x = var10000x != Integer.MAX_VALUE ? 1 : 0;
               }

               return com.larpclient.DecompiledValues.bool(var10000x);
            })
            .sorted(
               Comparator.comparingInt(Ranked::rank)
                  .thenComparing(var0x -> var0x.module().getDisplayName(), String.CASE_INSENSITIVE_ORDER)
                  .thenComparing(var0x -> var0x.module().getName())
            )
            .map(var0x -> var0x.module().getDisplayName())
            .distinct()
            .limit(6L)
            .toList();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
