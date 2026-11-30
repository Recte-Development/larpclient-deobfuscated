package com.larpclient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class gi {
   private static  Pattern l;
   private static  Pattern h;
   private static  Pattern e;
   private final List<gi.h> w;
   private static  String[] a;
   private static  String[] b;

   private gi(List<gi.h> var1) {
      this.w = List.copyOf(var1);
   }

   public List<gi.h> y() {
      return this.w;
   }

   public static gi b(String var0) {
      double var27 = 0;

      ArrayList var29 = null;
      ArrayList var31 = null;
      int var1 = m0.u;
      String var10000 = var0;
      if (var1 == 0) {
         if (var0 == null) {
            throw new IllegalArgumentException("Invalid timed lyrics size");
         }

         var10000 = var0;
      }

      if (var10000.length() <= 262144) {
         double var2;
         label166: {
            var2 = 0.0;
            Matcher var4 = e.matcher(var0);
            Matcher var24 = var4;
            if (var1 == 0) {
               if (!var4.find()) {
                  break label166;
               }

               var24 = var4;
            }

            var2 = Math.clamp(Double.parseDouble(var24.group(1)) / 1000.0, -60.0, 60.0);
         }

         ArrayList var5 = new ArrayList();
         String[] var6 = var0.split("\\R");
         int var7 = var6.length;
         int var8 = 0;

         label159:
         while (true) {
            int var25 = var8;

            label156:
            while (var25 < var7) {
               String var9 = var6[var8];
               if (var1 != 0) {
                  break label159;
               }

               Matcher var10 = l.matcher(var9);
               ArrayList var11 = new ArrayList();
               int var12 = 0;

               while (var10.find()) {
                  Matcher var26 = var10;
                  if (var1 == 0) {
                     var25 = Integer.parseInt(var10.group(2));
                     if (var1 != 0) {
                        continue label156;
                     }

                     if (var25 >= 60) {
                        continue;
                     }

                     var26 = var10;
                  }

                  label150: {
                     byte var10001 = 3;
                     if (var1 == 0) {
                        if (var26.group(3) == null) {
                           var27 = 0.0;
                           break label150;
                        }

                        var26 = var10;
                        var10001 = 3;
                     }

                     var27 = Double.parseDouble("0." + var26.group(var10001));
                  }

                  double var13 = var27;
                  var11.add(Integer.parseInt(var10.group(1)) * 60 + Integer.parseInt(var10.group(2)) + var13);
                  var12 = var10.end();
                  if (var1 != 0) {
                     break;
                  }
               }

               String var23;
               label132: {
                  var23 = var9.substring(var12).replaceAll("<\\d{1,3}:\\d{2}(?:\\.\\d+)?>", "").replaceAll("[\\p{Cntrl}\u00a7]", "").strip();
                  int var28 = var23.codePointCount(0, var23.length());
                  if (var1 == 0) {
                     if (var28 > 240) {
                        var23 = var23.substring(0, var23.offsetByCodePoints(0, 240));
                     }

                     var29 = var11;
                     if (var1 != 0) {
                        break label132;
                     }

                     var28 = var11.size();
                  }

                  var29 = var28 == 1 ? X(var9.substring(var12), var23, var2) : List.of();
               }

               List var14 = var29;

               label124: {
                  for (double var16 : var11) {
                     if (var1 != 0) {
                        break label124;
                     }

                     ArrayList var30 = var5;
                     if (var1 == 0) {
                        if (var5.size() >= 4096) {
                           throw new IllegalArgumentException("Too many timed lyric cues");
                        }

                        var30 = var5;
                     }

                     var30.add(new gi.h(Math.max(0.0, var16 - var2), var23, var14));
                     if (var1 != 0) {
                        break;
                     }
                  }

                  var8++;
               }

               if (var1 == 0) {
                  continue label159;
               }
               break;
            }

            var5.sort(Comparator.comparingDouble(gi.h::seconds));
            break;
         }

         ArrayList var18 = new ArrayList();

         for (gi.h var20 : var5) {
            label105: {
               var31 = var18;
               label104:
               if (var1 == 0) {
                  if (!var18.isEmpty()) {
                     var31 = var18;
                     if (var1 != 0) {
                        break label104;
                     }

                     if (((gi.h)var18.getLast()).seconds == var20.seconds) {
                        label184: {
                           gi.h var21 = (gi.h)var18.removeLast();
                           gi.h var32 = var21;
                           if (var1 == 0) {
                              if (var21.text.isEmpty()) {
                                 var10000 = var20.text;
                                 break label184;
                              }

                              var32 = var20;
                           }

                           if (var1 == 0) {
                              if (var32.text.isEmpty()) {
                                 var10000 = var21.text;
                                 break label184;
                              }

                              var32 = var21;
                           }

                           var10000 = var32.text + " / " + var20.text;
                        }

                        String var22 = var10000;
                        if (var1 == 0) {
                           if (var22.codePointCount(0, var22.length()) > 240) {
                              var22 = var22.substring(0, var22.offsetByCodePoints(0, 240));
                           }

                           var18.add(new gi.h(var20.seconds, var22));
                        }

                        if (var1 == 0) {
                           break label105;
                        }
                     }
                  }

                  var31 = var18;
               }

               var31.add(var20);
            }

            if (var1 != 0) {
               break;
            }
         }

         return new gi(var18);
      } else {
         throw new IllegalArgumentException("Invalid timed lyrics size");
      }
   }

   static List<Double> X(String var0, String var1, double var2) {
      int var14 = 0;
      int var15 = 0;
      int var17 = 0;
      int var18 = 0;
      int var19 = 0;
      ArrayList var21 = null;
      int var4 = m0.u;
      String var10000 = var1;
      if (var4 == 0) {
         if (var1.isBlank()) {
            return List.of();
         }

         var10000 = var0;
      }

      if (var10000.indexOf(60) >= 0) {
         ArrayList var5 = new ArrayList();
         Matcher var6 = h.matcher(var0);
         double var7 = Double.NaN;
         int var9 = 0;
         int var10 = 0;

         while (true) {
            if (var10 < var0.length()) {
               label134: {
                  var10000 = var0;
                  if (var4 == 0) {
                     var14 = var0.charAt(var10);
                     if (var4 != 0) {
                        break;
                     }

                     if (var14 == 60) {
                        var15 = (var6.find(var10) ? 1 : 0);
                        if (var4 != 0) {
                           break label134;
                        }

                        if (var15 != 0) {
                           var15 = var6.start();
                           if (var4 != 0) {
                              break label134;
                           }

                           if (var15 == var10) {
                              int var16 = Integer.parseInt(var6.group(2));
                              if (var4 == 0) {
                                 if (var16 >= 60) {
                                    return List.of();
                                 }

                                 var16 = Integer.parseInt(var6.group(1)) * 60 + Integer.parseInt(var6.group(2));
                              }

                              double var23;
                              label128: {
                                 var17 = var16;
                                 Matcher var10001 = var6;
                                 byte var10002 = 3;
                                 if (var4 == 0) {
                                    if (var6.group(3) == null) {
                                       var23 = 0.0;
                                       break label128;
                                    }

                                    var10001 = var6;
                                    var10002 = 3;
                                 }

                                 var23 = Double.parseDouble("0." + var10001.group(var10002));
                              }

                              var7 = var17 + var23;
                              var10 = var6.end();
                              if (var4 == 0) {
                                 continue;
                              }
                           }
                        }
                     }

                     var10000 = var0;
                  }

                  var15 = var10000.codePointAt(var10);
               }

               int var11;
               var11 = var15;
               var18 = var11;
               label109:
               if (var4 == 0) {
                  if (!Character.isWhitespace(var11)) {
                     var18 = var11;
                     if (var4 != 0) {
                        break label109;
                     }

                     if (!Character.isISOControl(var11)) {
                        var18 = var11;
                        if (var4 != 0) {
                           break label109;
                        }

                        if (var11 != 167) {
                           var18 = 0;
                           break label109;
                        }
                     }
                  }

                  var18 = 1;
               }

               int var12 = var18;
               var19 = var12;
               label86:
               if (var4 == 0) {
                  if (var12 == 0) {
                     var19 = var9;
                     if (var4 != 0) {
                        break label86;
                     }

                     if (var9 == 0) {
                        label157: {
                           int var20 = (com.larpclient.DecompiledValues.integer(Double.isNaN(var7)));
                           if (var4 == 0) {
                              if (var20 != 0) {
                                 return List.of();
                              }

                              var21 = var5;
                              if (var4 != 0) {
                                 break label157;
                              }

                              var20 = var5.size();
                           }

                           if (var20 >= 256) {
                              return List.of();
                           }

                           var21 = var5;
                        }

                        var21.add(Math.max(0.0, var7 - var2));
                        var7 = Double.NaN;
                     }
                  }

                  var19 = var12;
               }

               if (var4 == 0) {
                  var19 = var19 == 0 ? 1 : 0;
               }

               var9 = var19;
               var10 += Character.charCount(var11);
               if (var4 == 0) {
                  continue;
               }
            }

            if (var4 != 0) {
               return var5;
            }

            var14 = var5.size();
            break;
         }

         return var14 == var1.strip().split("\\s+").length ? var5 : List.of();
      } else {
         return List.of();
      }
   }

   public int P(double var1) {
      int var4 = 0;
      int var3 = m0.u;
      int var5 = this.w.size() - 1;
      int var6 = -1;

      int var10000;
      while (true) {
         if (var4 <= var5) {
            var10000 = var4;
            if (var3 != 0) {
               break;
            }

            label23: {
               int var7 = var4 + var5 >>> 1;
               double var9;
               var10000 = (var9 = this.w.get(var7).seconds - var1) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
               if (var3 == 0) {
                  if (var10000 <= 0) {
                     var6 = var7;
                     var4 = var7 + 1;
                     if (var3 == 0) {
                        break label23;
                     }
                  }

                  var10000 = var7 - 1;
               }

               var5 = var10000;
            }

            if (var3 == 0) {
               continue;
            }
         }

         var10000 = var6;
         break;
      }

      return var10000;
   }

   public String Q(int var1, double var2) {
      int var4 = m0.u;
      int var10000 = var1;
      if (var4 == 0) {
         if (var1 < 0) {
            return "";
         }

         var10000 = var1;
      }

      if (var4 == 0) {
         if (var10000 >= this.w.size()) {
            return "";
         }

         double var5;
         var10000 = (var5 = var2 - this.w.get(var1).seconds - 18.0) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      }

      return var10000 > 0 ? "" : this.w.get(var1).text;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record h(double seconds, String text, List<Double> words) {
      public h(double seconds, String text, List<Double> words) {
         words = List.copyOf(words);
         this.seconds = seconds;
         this.text = text;
         this.words = words;
      }

      public h(double var1, String var3) {
         this(var1, var3, List.of());
      }
   }
}
