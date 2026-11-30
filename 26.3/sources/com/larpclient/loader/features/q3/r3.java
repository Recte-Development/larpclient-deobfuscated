package com.larpclient.loader.features.q3;

import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class r3 {
   private static  Pattern J;
   private static  String[] a;
   private static  String[] b;

   private r3() {
   }

   private static String Y(String var0) {
      return Normalizer.normalize(var0, Form.NFKC).replaceAll("[\u00a7&][0-9a-fk-orxA-FK-ORX]", "").replaceAll("\\p{Cf}", "").strip();
   }

   public static int w(String var0) {
      byte var10000 = (byte)((byte)(iq.Mk ? 1 : 0) ? 1 : 0);
      Matcher var2 = J.matcher(Y(var0));
      boolean var1 = (var10000 != 0);
      Matcher var4 = var2;
      if (!var1) {
         if (!var2.find()) {
            return -1;
         }

         var4 = var2;
      }

      int var3 = Integer.parseInt(var4.group(1));
      var10000 = (byte)((byte)(var2.find() ? 1 : 0) ? 1 : 0);
      if (!var1) {
         var10000 = (byte)(var10000 != 0 ? -1 : var3);
      }

      return var10000;
   }

   public static boolean C(String var0) {
      int var10000 = (((iq.Mk ? 1 : 0) != 0) ? 1 : 0);
      Matcher var2 = J.matcher(Y(var0));
      boolean var1 = (var10000 != 0);
      var10000 = w(var0);
      if (!var1) {
         if (var10000 <= 0) {
            return false;
         }

         if (var1) {
            return var2.group(2) != null;
         }

         var10000 = (((var2.find() ? 1 : 0) != 0) ? 1 : 0);
      }

      return var10000 == 0 ? false : var2.group(2) != null;
   }

   public static com.larpclient.loader.features.q3.r3.d f(int var0, int var1, boolean var2, int var3) {
      boolean var10 = false;
      boolean var4 = iq.Mk;
      int var10000 = var0;
      if (!var4) {
         if (var0 < 1) {
            throw new IllegalArgumentException("Ranks must be 1-9");
         }

         var10000 = var0;
      }

      if (!var4) {
         if (var10000 > 9) {
            throw new IllegalArgumentException("Ranks must be 1-9");
         }

         var10000 = var1;
      }

      if (!var4) {
         if (var10000 < 1) {
            throw new IllegalArgumentException("Ranks must be 1-9");
         }

         var10000 = var1;
      }

      if (!var4) {
         if (var10000 > 9) {
            throw new IllegalArgumentException("Ranks must be 1-9");
         }

         var10000 = (var2 ? 1 : 0);
      }

      label158: {
         if (!var4) {
            if (var10000 != 0) {
               if (var0 > var1) {
                  return new com.larpclient.loader.features.q3.r3.d(var0, var1);
               }
               break label158;
            }

            var10000 = var1;
         }

         if (var10000 > var0) {
            return new com.larpclient.loader.features.q3.r3.d(var0, var1);
         }
      }

      ArrayList var5 = new ArrayList();
      int var6 = 1;

      while (true) {
         if (var6 <= 9) {
            var10 = true;
            if (var4) {
               break;
            }

            int var7 = 1;

            label141: {
               while (var7 <= 9) {
                  if (var4) {
                     break label141;
                  }

                  label185: {
                     label136: {
                        label186: {
                           var10000 = (var2 ? 1 : 0);
                           if (!var4) {
                              if (var2 != false) {
                                 if (var6 <= var7) {
                                    break label185;
                                 }
                                 break label186;
                              }

                              var10000 = var7;
                           }

                           if (var4) {
                              break label136;
                           }

                           if (var10000 <= var6) {
                              break label185;
                           }
                        }

                        var10000 = var6;
                     }

                     if (!var4 && (var10000 == var0 || !var4 && var7 == var1)) {
                        var5.add(new com.larpclient.loader.features.q3.r3.d(var6, var7));
                     }
                  }

                  var7++;
                  if (var4) {
                     break;
                  }
               }

               var6++;
            }

            if (!var4) {
               continue;
            }
         }

         if (var4) {
            return (com.larpclient.loader.features.q3.r3.d)var5;
         }

         var10 = var5.isEmpty();
         break;
      }

      if (var10) {
         var6 = 1;

         while (var6 <= 9) {
            int var9 = 1;

            label97: {
               while (var9 <= 9) {
                  if (var4) {
                     break label97;
                  }

                  label92: {
                     label190: {
                        var10000 = (var2 ? 1 : 0);
                        if (!var4) {
                           if (var2 != false) {
                              if (var6 <= var9) {
                                 break label92;
                              }
                              break label190;
                           }

                           var10000 = var9;
                        }

                        if (var4 || var10000 <= var6) {
                           break label92;
                        }
                     }

                     var5.add(new com.larpclient.loader.features.q3.r3.d(var6, var9));
                  }

                  var9++;
                  if (var4) {
                     break;
                  }
               }

               var6++;
            }

            if (var4) {
               break;
            }
         }
      }

      return (com.larpclient.loader.features.q3.r3.d)var5.get(Math.floorMod(var3, var5.size()));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static class d { public d(Object... args) {} 
    public static boolean host(Object... args) { return false; }

    public static boolean viewer(Object... args) { return false; }
}
}
